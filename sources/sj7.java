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
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj7 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d7, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // gfc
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
                zj7 zj7Var = (zj7) obj2;
                zj7Var.e2 = (String) obj;
                uj7 uj7Var = zj7Var.o2;
                gl.r(uj7Var);
                gl.e3(uj7Var, 100L);
                break;
            case 1:
                wk7 wk7Var = (wk7) obj2;
                View view = (View) obj;
                va vaVar = wk7Var.b;
                if (view instanceof vk7) {
                    vaVar.getClass();
                    int S = RecyclerView.S(view);
                    tac G = vaVar.g3.G(S);
                    if (G != null) {
                        vk7 vk7Var = (vk7) view;
                        vk7Var.setPosition(wk7Var.c(S));
                        vk7Var.b(wk7Var.f == G.d, true);
                        boolean contains = wk7Var.e.contains(Integer.valueOf(G.d));
                        if (vk7Var.h != contains) {
                            vk7Var.h = contains;
                            vk7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                va vaVar2 = (va) obj2;
                View view2 = (View) obj;
                if (view2 instanceof vk7) {
                    fdb fdbVar = (fdb) vaVar2.o3;
                    fdbVar.b.getClass();
                    ((vk7) view2).setPosition(fdbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                cn7 cn7Var = (cn7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    cn7Var.E0();
                    break;
                }
                break;
            case 4:
                zn7 zn7Var = (zn7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = zn7Var.d;
                if (!hashSet.remove(num)) {
                    hashSet.add(num);
                }
                zn7.P0(zn7Var.b[0]);
                zn7Var.Q0(true);
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    qu7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((d51) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                ndb ndbVar = (ndb) ((az7) obj2);
                jeb jebVar = ndbVar.o2;
                jebVar.Y0.p((y57) obj);
                rab rabVar = jebVar.L1;
                if (rabVar != null && jebVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(rabVar.y);
                    boolean z = !isEmpty;
                    ((oh8) jebVar.k1.c).a(!jebVar.Y0.j(), false);
                    jebVar.k1.setVisibility(0);
                    jebVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new q58((byte) 21, (Object) ndbVar, z)).start();
                }
                if (jebVar.B0.i()) {
                    ArrayList arrayList2 = jebVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            rab rabVar2 = ((sl2) obj3).n;
                            if (rabVar2 != null && rabVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                jebVar.l0(i, true, true);
                break;
            case 9:
                e18 e18Var = (e18) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = e18Var.h;
                if (e18Var.getContext() != null) {
                    r7 = e18Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - gl.n;
                    if (kha.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= gl.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((e18Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        t43 t43Var = t43.h;
                        duration.setInterpolator(t43Var).start();
                        e18Var.N.animate().alpha(intValue > gl.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t43Var);
                        break;
                    }
                }
                break;
            case 10:
                z58 z58Var = (z58) obj2;
                View view3 = (View) obj;
                g68 g68Var = z58Var.q0;
                if (!(view3 instanceof c68)) {
                    if (!(view3 instanceof hnb)) {
                        if (!(view3 instanceof y58)) {
                            if (!(view3 instanceof kg5)) {
                                if (!(view3 instanceof m58)) {
                                    if (!(view3 instanceof f68)) {
                                        if (view3 instanceof x58) {
                                            ((x58) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        z58Var.l((f68) view3);
                                        break;
                                    }
                                } else {
                                    ((m58) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(g68Var.getThemedColor(pqb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(g68Var.getThemedColor(pqb.d6));
                            ((y58) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(g68Var.getThemedColor(pqb.d6));
                        ((hnb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(g68Var.getThemedColor(pqb.d6));
                    ((c68) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((u58) obj2).b((Canvas) obj);
                break;
            case 12:
                ((x58) obj2).c.d();
                break;
            case 13:
                cfb cfbVar = (cfb) obj2;
                cfbVar.k1 = false;
                cfbVar.U();
                break;
            case 14:
                p98 p98Var = (p98) obj2;
                p98Var.E1.b(p98Var.H1, true, 0, ((Long) obj).longValue());
                p98Var.dismiss();
                break;
            case 15:
                zi8 zi8Var = (zi8) obj2;
                bj8 bj8Var = (bj8) obj;
                zi8Var.h = bj8Var;
                zi8Var.c.a(bj8Var, true);
                gl.e3(new h58(zi8Var, (byte) 29), 200L);
                break;
            case 16:
                ((kr1) obj2).F(((Integer) obj).intValue());
                break;
            case 17:
                kl8 kl8Var = (kl8) obj2;
                kl8Var.r = ((Integer) obj).intValue();
                View E1 = kl8Var.d.E1(4);
                if (E1 instanceof xnb) {
                    xnb xnbVar = (xnb) E1;
                    if (xnbVar.getFixedSize() <= 0 && kl8Var.r > 0) {
                        xnbVar.setText(kl8Var.Y());
                        kl8Var.X(true);
                        break;
                    }
                }
                kl8Var.d.g3.O(true);
                kl8Var.X(true);
                break;
            case 18:
                qab qabVar = (qab) obj;
                bhc bhcVar = ((ro8) obj2).n;
                if (bhcVar != null) {
                    bhcVar.setHDRInfo(qabVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.E0(true);
                break;
            case 20:
                s76[] s76VarArr = (s76[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                ViewPropertyAnimator scaleY = s76VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                t43 t43Var2 = t43.h;
                km8.t(scaleY, t43Var2, 600L);
                s76VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(t43Var2).setDuration(600L).start();
                break;
            case 21:
                k19 k19Var = (k19) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (k19Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        k19Var.G = true;
                    } else {
                        k19Var.E = tL_messages_stickerSet;
                    }
                    k19Var.e();
                    break;
                }
                break;
            case 22:
                d29 d29Var = (d29) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                n29 n29Var = d29Var.b;
                if (!d29Var.F && tL_exportedContactToken != null) {
                    d29Var.r = tL_exportedContactToken;
                    d29Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = d29Var.c.b;
                    if (!TextUtils.equals(n29Var.f, str2) || n29Var.h) {
                        n29Var.f = str2;
                        n29Var.h = false;
                        n29Var.I5 = null;
                        n29Var.J5 = 0;
                    }
                    if (!TextUtils.equals(n29Var.d, str)) {
                        n29Var.d = str;
                        Utilities.e.c(new in3(str, new f29(n29Var, str, (byte) 0)));
                    }
                    n29Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                n29 n29Var2 = (n29) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    n29Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                n29Var2.invalidate();
                break;
            case 24:
                f39 f39Var = (f39) obj2;
                f39Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", f39Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                cv1 cv1Var = new cv1(bundle);
                cv1Var.aa = true;
                f39Var.presentFragment(cv1Var);
                break;
            case 25:
                gl.u1((k42) obj2);
                gl.e3((Runnable) obj, 80L);
                break;
            case 26:
                q39 q39Var = (q39) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = q39Var.L;
                if (!q39Var.U) {
                    q39Var.J = bitmap;
                    Bitmap bitmap2 = q39Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    q39Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    q39Var.M = paint;
                    paint.setShader(q39Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    gl.i(colorMatrix, pqb.I.o() ? 0.08f : 1.25f);
                    gl.h(colorMatrix, pqb.I.o() ? 0.02f : -0.15f);
                    q39Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    q39Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    q39Var.J.recycle();
                    break;
                }
            case 27:
                r79 r79Var = (r79) obj2;
                r79Var.V1.setLoading(false);
                ym0.j(r79Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                tf9 tf9Var = ((vf9) obj2).d;
                if (tf9Var != null) {
                    tf9Var.run();
                    break;
                }
                break;
            default:
                ((gj9) obj2).Q.T1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
