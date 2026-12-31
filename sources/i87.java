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
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i87 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L169;
     */
    @Override // yjf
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
                s87 s87Var = (s87) obj2;
                s87Var.n.y(s87Var.f.W((View) obj));
                break;
            case 1:
                w97 w97Var = (w97) obj2;
                Integer num = (Integer) obj;
                w97Var.getClass();
                boolean z = num.intValue() - w97Var.d.d > pm.M(20.0f);
                w97Var.e0 = z;
                float f = w97Var.f0;
                if (z) {
                    f = Math.min(f, (w97Var.I.getHeight() - num.intValue()) - w97Var.g0.getMeasuredHeight());
                }
                w97Var.g0.animate().translationY(f - w97Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 2:
                bm7 bm7Var = (bm7) obj2;
                bm7Var.d2 = (String) obj;
                js6 js6Var = bm7Var.n2;
                pm.r(js6Var);
                pm.i3(js6Var, 100L);
                break;
            case 3:
                dn7 dn7Var = (dn7) obj2;
                View view = (View) obj;
                za zaVar = dn7Var.b;
                if (view instanceof cn7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    aff G = zaVar.j3.G(U);
                    if (G != null) {
                        cn7 cn7Var = (cn7) view;
                        cn7Var.setPosition(dn7Var.c(U));
                        cn7Var.b(dn7Var.f == G.d, true);
                        boolean contains = dn7Var.e.contains(Integer.valueOf(G.d));
                        if (cn7Var.h != contains) {
                            cn7Var.h = contains;
                            cn7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 4:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof cn7) {
                    kdb kdbVar = (kdb) zaVar2.r3;
                    kdbVar.b.getClass();
                    ((cn7) view2).setPosition(kdbVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 5:
                kp7 kp7Var = (kp7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    kp7Var.y0();
                    break;
                }
                break;
            case 6:
                ((View) obj2).invalidate();
                break;
            case 7:
                nxc nxcVar = (nxc) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    uy7.s(2131749457, nxcVar);
                    break;
                }
                break;
            case 8:
                ((k61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 9:
                sdb sdbVar = (sdb) ((g38) obj2);
                neb nebVar = sdbVar.k2;
                nebVar.b1.p((z77) obj);
                bbb bbbVar = nebVar.O1;
                if (bbbVar != null && nebVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(bbbVar.y);
                    boolean z2 = !isEmpty;
                    ((vk8) nebVar.n1.c).a(!nebVar.b1.j(), false);
                    nebVar.n1.setVisibility(0);
                    nebVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new xw7((Object) sdbVar, z2, (byte) 19)).start();
                }
                if (nebVar.E0.i()) {
                    ArrayList arrayList2 = nebVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            bbb bbbVar2 = ((ql2) obj3).n;
                            if (bbbVar2 != null && bbbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                nebVar.l0(i, true, true);
                break;
            case 10:
                g58 g58Var = (g58) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = g58Var.h;
                if (g58Var.getContext() != null) {
                    r8 = g58Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - pm.n;
                    if (oia.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= pm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((g58Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        t43 t43Var = t43.h;
                        duration.setInterpolator(t43Var).start();
                        g58Var.Q.animate().alpha(intValue > pm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t43Var);
                        break;
                    }
                }
                break;
            case 11:
                o98 o98Var = (o98) obj2;
                View view3 = (View) obj;
                w98 w98Var = o98Var.t0;
                if (!(view3 instanceof r98)) {
                    if (!(view3 instanceof rre)) {
                        if (!(view3 instanceof n98)) {
                            if (!(view3 instanceof xi5)) {
                                if (!(view3 instanceof e98)) {
                                    if (!(view3 instanceof v98)) {
                                        if (view3 instanceof m98) {
                                            ((m98) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        o98Var.l((v98) view3);
                                        break;
                                    }
                                } else {
                                    ((e98) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(w98Var.getThemedColor(ave.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(w98Var.getThemedColor(ave.X5));
                            ((n98) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(w98Var.getThemedColor(ave.X5));
                        ((rre) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(w98Var.getThemedColor(ave.X5));
                    ((r98) view3).updateColors();
                    break;
                }
                break;
            case 12:
                ((j98) obj2).c((Canvas) obj);
                break;
            case 13:
                ((m98) obj2).c.d();
                break;
            case 14:
                efb efbVar = (efb) obj2;
                efbVar.n1 = false;
                efbVar.U();
                break;
            case 15:
                vc8 vc8Var = (vc8) obj2;
                vc8Var.D1.i(vc8Var.G1, true, 0, ((Long) obj).longValue());
                vc8Var.dismiss();
                break;
            case 16:
                hm8 hm8Var = (hm8) obj2;
                jm8 jm8Var = (jm8) obj;
                hm8Var.h = jm8Var;
                hm8Var.c.a(jm8Var, true);
                pm.i3(new ke8(hm8Var, (byte) 21), 200L);
                break;
            case 17:
                ((tr1) obj2).C(((Integer) obj).intValue());
                break;
            case 18:
                qo8 qo8Var = (qo8) obj2;
                qo8Var.r = ((Integer) obj).intValue();
                View K1 = qo8Var.d.K1(4);
                if (K1 instanceof hse) {
                    hse hseVar = (hse) K1;
                    if (hseVar.getFixedSize() <= 0 && qo8Var.r > 0) {
                        hseVar.setText(qo8Var.f0());
                        qo8Var.e0(true);
                        break;
                    }
                }
                qo8Var.d.j3.O(true);
                qo8Var.e0(true);
                break;
            case 19:
                abb abbVar = (abb) obj;
                xlf xlfVar = ((ur8) obj2).n;
                if (xlfVar != null) {
                    xlfVar.setHDRInfo(abbVar);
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
                aa6[] aa6VarArr = (aa6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                ViewPropertyAnimator scaleY = aa6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                t43 t43Var2 = t43.h;
                qp8.u(scaleY, t43Var2, 600L);
                aa6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(t43Var2).setDuration(600L).start();
                break;
            case 22:
                d49 d49Var = (d49) obj2;
                dpd dpdVar = (dpd) obj;
                if (d49Var.H == null) {
                    if (dpdVar == null || dpdVar.documents == null) {
                        d49Var.J = true;
                    } else {
                        d49Var.H = dpdVar;
                    }
                    d49Var.e();
                    break;
                }
                break;
            case 23:
                x49 x49Var = (x49) obj2;
                pxb pxbVar = (pxb) obj;
                h59 h59Var = x49Var.b;
                if (!x49Var.I && pxbVar != null) {
                    x49Var.r = pxbVar;
                    x49Var.s = 0L;
                    String str = pxbVar.url;
                    String str2 = x49Var.c.b;
                    if (!TextUtils.equals(h59Var.f, str2) || h59Var.h) {
                        h59Var.f = str2;
                        h59Var.h = false;
                        h59Var.Q5 = null;
                        h59Var.R5 = 0;
                    }
                    if (!TextUtils.equals(h59Var.d, str)) {
                        h59Var.d = str;
                        Utilities.e.b(new uo3(str, new z49(h59Var, str, (byte) 0)));
                    }
                    h59Var.setLinkExpires(pxbVar.expires);
                    break;
                }
                break;
            case 24:
                h59 h59Var2 = (h59) obj2;
                dpd dpdVar2 = (dpd) obj;
                if (dpdVar2 != null && (arrayList = dpdVar2.documents) != null && !arrayList.isEmpty()) {
                    h59Var2.y8 = dpdVar2.documents.get(0);
                }
                h59Var2.invalidate();
                break;
            case 25:
                y59 y59Var = (y59) obj2;
                y59Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", y59Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                wu1 wu1Var = new wu1(bundle);
                wu1Var.la = true;
                y59Var.presentFragment(wu1Var);
                break;
            case 26:
                pm.x1((q51) obj2);
                pm.i3((Runnable) obj, 80L);
                break;
            case 27:
                i69 i69Var = (i69) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = i69Var.O;
                if (!i69Var.X) {
                    i69Var.M = bitmap;
                    Bitmap bitmap2 = i69Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    i69Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    i69Var.P = paint;
                    paint.setShader(i69Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    pm.i(colorMatrix, ave.I.o() ? 0.08f : 1.25f);
                    pm.h(colorMatrix, ave.I.o() ? 0.02f : -0.15f);
                    i69Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    i69Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    i69Var.M.recycle();
                    break;
                }
            case 28:
                z99 z99Var = (z99) obj2;
                z99Var.U1.setLoading(false);
                x3h.j(z99Var.getContext(), (jxb) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                ph9 ph9Var = ((sh9) obj2).h;
                if (ph9Var != null) {
                    ph9Var.run();
                    break;
                }
                break;
        }
    }
}
