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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi7 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d7, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.O1.y) != false) goto L171;
     */
    @Override // yvc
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
                ui7 ui7Var = (ui7) obj2;
                Integer num = (Integer) obj;
                ui7Var.getClass();
                boolean z = num.intValue() - ui7Var.d.d > cm.M(20.0f);
                ui7Var.e0 = z;
                float f = ui7Var.f0;
                if (z) {
                    f = Math.min(f, (ui7Var.I.getHeight() - num.intValue()) - ui7Var.g0.getMeasuredHeight());
                }
                ui7Var.g0.animate().translationY(f - ui7Var.g0.getTop()).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 1:
                zu7 zu7Var = (zu7) obj2;
                zu7Var.d2 = (String) obj;
                zi7 zi7Var = zu7Var.n2;
                cm.r(zi7Var);
                cm.g3(zi7Var, 100L);
                break;
            case 2:
                aw7 aw7Var = (aw7) obj2;
                View view = (View) obj;
                za zaVar = aw7Var.b;
                if (view instanceof zv7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    zqc G = zaVar.k3.G(U);
                    if (G != null) {
                        zv7 zv7Var = (zv7) view;
                        zv7Var.setPosition(aw7Var.c(U));
                        zv7Var.b(aw7Var.f == G.d, true);
                        boolean contains = aw7Var.e.contains(Integer.valueOf(G.d));
                        if (zv7Var.h != contains) {
                            zv7Var.h = contains;
                            zv7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof zv7) {
                    nsb nsbVar = (nsb) zaVar2.s3;
                    nsbVar.b.getClass();
                    ((zv7) view2).setPosition(nsbVar.c(RecyclerView.U(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 4:
                jy7 jy7Var = (jy7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    jy7Var.x0();
                    break;
                }
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    r78.s(2131749500, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((f71) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                vsb vsbVar = (vsb) ((ic8) obj2);
                qtb qtbVar = vsbVar.i2;
                qtbVar.b1.p((ug7) obj);
                aqb aqbVar = qtbVar.O1;
                if (aqbVar != null && qtbVar.S1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(aqbVar.y);
                    boolean z2 = !isEmpty;
                    ((zu8) qtbVar.n1.c).a(!qtbVar.b1.j(), false);
                    qtbVar.n1.setVisibility(0);
                    qtbVar.n1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new lb8((byte) 18, (Object) vsbVar, z2)).start();
                }
                if (qtbVar.E0.i()) {
                    ArrayList arrayList2 = qtbVar.E0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r8 < size) {
                            Object obj3 = arrayList2.get(r8);
                            r8++;
                            aqb aqbVar2 = ((yo2) obj3).n;
                            if (aqbVar2 != null && aqbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                qtbVar.l0(i, true, true);
                break;
            case 9:
                me8 me8Var = (me8) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = me8Var.h;
                if (me8Var.getContext() != null) {
                    r8 = me8Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - cm.n;
                    if (hwa.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= cm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((me8Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r8 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        i83 i83Var = i83.h;
                        duration.setInterpolator(i83Var).start();
                        me8Var.Q.animate().alpha(intValue > cm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(i83Var);
                        break;
                    }
                }
                break;
            case 10:
                jj8 jj8Var = (jj8) obj2;
                View view3 = (View) obj;
                qj8 qj8Var = jj8Var.t0;
                if (!(view3 instanceof mj8)) {
                    if (!(view3 instanceof b3c)) {
                        if (!(view3 instanceof ij8)) {
                            if (!(view3 instanceof qq5)) {
                                if (!(view3 instanceof xi8)) {
                                    if (!(view3 instanceof pj8)) {
                                        if (view3 instanceof hj8) {
                                            ((hj8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        jj8Var.l((pj8) view3);
                                        break;
                                    }
                                } else {
                                    ((xi8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
                            ((ij8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
                        ((b3c) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
                    ((mj8) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((ej8) obj2).c((Canvas) obj);
                break;
            case 12:
                ((hj8) obj2).c.d();
                break;
            case 13:
                kub kubVar = (kub) obj2;
                kubVar.n1 = false;
                kubVar.U();
                break;
            case 14:
                an8 an8Var = (an8) obj2;
                an8Var.D1.b(an8Var.G1, true, 0, ((Long) obj).longValue());
                an8Var.dismiss();
                break;
            case 15:
                lw8 lw8Var = (lw8) obj2;
                nw8 nw8Var = (nw8) obj;
                lw8Var.h = nw8Var;
                lw8Var.c.a(nw8Var, true);
                cm.g3(new pr8(lw8Var, (byte) 14), 200L);
                break;
            case 16:
                ((jt1) obj2).E(((Integer) obj).intValue());
                break;
            case 17:
                wy8 wy8Var = (wy8) obj2;
                wy8Var.r = ((Integer) obj).intValue();
                View I1 = wy8Var.d.I1(4);
                if (I1 instanceof r3c) {
                    r3c r3cVar = (r3c) I1;
                    if (r3cVar.getFixedSize() <= 0 && wy8Var.r > 0) {
                        r3cVar.setText(wy8Var.h0());
                        wy8Var.g0(true);
                        break;
                    }
                }
                wy8Var.d.k3.O(true);
                wy8Var.g0(true);
                break;
            case 18:
                zpb zpbVar = (zpb) obj;
                xxc xxcVar = ((f29) obj2).n;
                if (xxcVar != null) {
                    xxcVar.setHDRInfo(zpbVar);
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
                mi6[] mi6VarArr = (mi6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.v7;
                ViewPropertyAnimator scaleY = mi6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                i83 i83Var2 = i83.h;
                wz8.u(scaleY, i83Var2, 600L);
                mi6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(i83Var2).setDuration(600L).start();
                break;
            case 21:
                df9 df9Var = (df9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (df9Var.H == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        df9Var.J = true;
                    } else {
                        df9Var.H = tL_messages_stickerSet;
                    }
                    df9Var.e();
                    break;
                }
                break;
            case 22:
                xf9 xf9Var = (xf9) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                hg9 hg9Var = xf9Var.b;
                if (!xf9Var.I && tL_exportedContactToken != null) {
                    xf9Var.r = tL_exportedContactToken;
                    xf9Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = xf9Var.c.b;
                    if (!TextUtils.equals(hg9Var.f, str2) || hg9Var.h) {
                        hg9Var.f = str2;
                        hg9Var.h = false;
                        hg9Var.L5 = null;
                        hg9Var.M5 = 0;
                    }
                    if (!TextUtils.equals(hg9Var.d, str)) {
                        hg9Var.d = str;
                        Utilities.e.b(new ks3(str, new zf9(hg9Var, str, (byte) 0)));
                    }
                    hg9Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                hg9 hg9Var2 = (hg9) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    hg9Var2.t8 = tL_messages_stickerSet2.documents.get(0);
                }
                hg9Var2.invalidate();
                break;
            case 24:
                xg9 xg9Var = (xg9) obj2;
                xg9Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", xg9Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                zw1 zw1Var = new zw1(bundle);
                zw1Var.ia = true;
                xg9Var.presentFragment(zw1Var);
                break;
            case 25:
                cm.w1((u62) obj2);
                cm.g3((Runnable) obj, 80L);
                break;
            case 26:
                ih9 ih9Var = (ih9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = ih9Var.O;
                if (!ih9Var.X) {
                    ih9Var.M = bitmap;
                    Bitmap bitmap2 = ih9Var.M;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ih9Var.N = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    ih9Var.P = paint;
                    paint.setShader(ih9Var.N);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    cm.i(colorMatrix, j6c.I.o() ? 0.08f : 1.25f);
                    cm.h(colorMatrix, j6c.I.o() ? 0.02f : -0.15f);
                    ih9Var.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    ih9Var.N.setLocalMatrix(matrix);
                    break;
                } else {
                    ih9Var.M.recycle();
                    break;
                }
            case 27:
                il9 il9Var = (il9) obj2;
                il9Var.U1.setLoading(false);
                xo0.j(il9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                dt9 dt9Var = ((gt9) obj2).d;
                if (dt9Var != null) {
                    dt9Var.run();
                    break;
                }
                break;
            default:
                ((tw9) obj2).T.X1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
