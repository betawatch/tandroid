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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk7 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d5, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 2;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                uk7 uk7Var = (uk7) obj2;
                uk7Var.e2 = (String) obj;
                pk7 pk7Var = uk7Var.o2;
                hm.r(pk7Var);
                hm.d3(pk7Var, 100L);
                break;
            case 1:
                rl7 rl7Var = (rl7) obj2;
                View view = (View) obj;
                wa waVar = rl7Var.b;
                if (view instanceof ql7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    ebc G = waVar.g3.G(S);
                    if (G != null) {
                        ql7 ql7Var = (ql7) view;
                        ql7Var.setPosition(rl7Var.c(S));
                        ql7Var.b(rl7Var.f == G.d, true);
                        boolean contains = rl7Var.e.contains(Integer.valueOf(G.d));
                        if (ql7Var.h != contains) {
                            ql7Var.h = contains;
                            ql7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                wa waVar2 = (wa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ql7) {
                    odb odbVar = (odb) waVar2.o3;
                    odbVar.b.getClass();
                    ((ql7) view2).setPosition(odbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                xn7 xn7Var = (xn7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    xn7Var.E0();
                    break;
                }
                break;
            case 4:
                qo7 qo7Var = (qo7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = qo7Var.d;
                if (!hashSet.remove(num)) {
                    hashSet.add(num);
                }
                qo7.J0(qo7Var.b[0]);
                qo7Var.K0(true);
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    av7.s(2131749525, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((c61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                wdb wdbVar = (wdb) ((mz7) obj2);
                seb sebVar = wdbVar.u2;
                sebVar.Y0.p((s67) obj);
                zab zabVar = sebVar.L1;
                if (zabVar != null && sebVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(zabVar.y);
                    boolean z = !isEmpty;
                    ((xh8) sebVar.k1.c).a(!sebVar.Y0.j(), false);
                    sebVar.k1.setVisibility(0);
                    sebVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new z58((byte) 21, (Object) wdbVar, z)).start();
                }
                if (sebVar.B0.i()) {
                    ArrayList arrayList2 = sebVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            zab zabVar2 = ((qm2) obj3).n;
                            if (zabVar2 != null && zabVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                sebVar.l0(i, true, true);
                break;
            case 9:
                o18 o18Var = (o18) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = o18Var.h;
                if (o18Var.getContext() != null) {
                    r7 = o18Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - hm.n;
                    if (rha.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= hm.L(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((o18Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        r53 r53Var = r53.h;
                        duration.setInterpolator(r53Var).start();
                        o18Var.N.animate().alpha(intValue > hm.L(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(r53Var);
                        break;
                    }
                }
                break;
            case 10:
                i68 i68Var = (i68) obj2;
                View view3 = (View) obj;
                p68 p68Var = i68Var.q0;
                if (!(view3 instanceof l68)) {
                    if (!(view3 instanceof tnb)) {
                        if (!(view3 instanceof h68)) {
                            if (!(view3 instanceof fh5)) {
                                if (!(view3 instanceof v58)) {
                                    if (!(view3 instanceof o68)) {
                                        if (view3 instanceof g68) {
                                            ((g68) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        i68Var.l((o68) view3);
                                        break;
                                    }
                                } else {
                                    ((v58) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(p68Var.getThemedColor(brb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(p68Var.getThemedColor(brb.d6));
                            ((h68) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(p68Var.getThemedColor(brb.d6));
                        ((tnb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(p68Var.getThemedColor(brb.d6));
                    ((l68) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((d68) obj2).b((Canvas) obj);
                break;
            case 12:
                ((g68) obj2).c.d();
                break;
            case 13:
                lfb lfbVar = (lfb) obj2;
                lfbVar.k1 = false;
                lfbVar.U();
                break;
            case 14:
                aa8 aa8Var = (aa8) obj2;
                aa8Var.E1.b(aa8Var.H1, true, 0, ((Long) obj).longValue());
                aa8Var.dismiss();
                break;
            case 15:
                jj8 jj8Var = (jj8) obj2;
                lj8 lj8Var = (lj8) obj;
                jj8Var.h = lj8Var;
                jj8Var.c.a(lj8Var, true);
                hm.d3(new aj8(jj8Var, b2), 200L);
                break;
            case 16:
                ((is1) obj2).F(((Integer) obj).intValue());
                break;
            case 17:
                ul8 ul8Var = (ul8) obj2;
                ul8Var.r = ((Integer) obj).intValue();
                View D1 = ul8Var.d.D1(4);
                if (D1 instanceof job) {
                    job jobVar = (job) D1;
                    if (jobVar.getFixedSize() <= 0 && ul8Var.r > 0) {
                        jobVar.setText(ul8Var.a0());
                        ul8Var.Z(true);
                        break;
                    }
                }
                ul8Var.d.g3.O(true);
                ul8Var.Z(true);
                break;
            case 18:
                yab yabVar = (yab) obj;
                mhc mhcVar = ((ap8) obj2).n;
                if (mhcVar != null) {
                    mhcVar.setHDRInfo(yabVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.F0(true);
                break;
            case 20:
                n86[] n86VarArr = (n86[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.e7;
                ViewPropertyAnimator scaleY = n86VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                r53 r53Var2 = r53.h;
                um8.t(scaleY, r53Var2, 600L);
                n86VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(r53Var2).setDuration(600L).start();
                break;
            case 21:
                s19 s19Var = (s19) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (s19Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        s19Var.G = true;
                    } else {
                        s19Var.E = tL_messages_stickerSet;
                    }
                    s19Var.e();
                    break;
                }
                break;
            case 22:
                m29 m29Var = (m29) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                w29 w29Var = m29Var.b;
                if (!m29Var.F && tL_exportedContactToken != null) {
                    m29Var.r = tL_exportedContactToken;
                    m29Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = m29Var.c.b;
                    if (!TextUtils.equals(w29Var.f, str2) || w29Var.h) {
                        w29Var.f = str2;
                        w29Var.h = false;
                        w29Var.I5 = null;
                        w29Var.J5 = 0;
                    }
                    if (!TextUtils.equals(w29Var.d, str)) {
                        w29Var.d = str;
                        Utilities.e.c(new fo3(str, new o29(w29Var, str, (byte) 0)));
                    }
                    w29Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                w29 w29Var2 = (w29) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    w29Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                w29Var2.invalidate();
                break;
            case 24:
                m39 m39Var = (m39) obj2;
                m39Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", m39Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                zv1 zv1Var = new zv1(bundle);
                zv1Var.aa = true;
                m39Var.presentFragment(zv1Var);
                break;
            case 25:
                hm.t1((g52) obj2);
                hm.d3((Runnable) obj, 80L);
                break;
            case 26:
                x39 x39Var = (x39) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = x39Var.L;
                if (!x39Var.U) {
                    x39Var.J = bitmap;
                    Bitmap bitmap2 = x39Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    x39Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    x39Var.M = paint;
                    paint.setShader(x39Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    hm.i(colorMatrix, brb.I.o() ? 0.08f : 1.25f);
                    hm.h(colorMatrix, brb.I.o() ? 0.02f : -0.15f);
                    x39Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    x39Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    x39Var.J.recycle();
                    break;
                }
            case 27:
                y79 y79Var = (y79) obj2;
                y79Var.V1.setLoading(false);
                yn0.j(y79Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                dg9 dg9Var = ((fg9) obj2).d;
                if (dg9Var != null) {
                    dg9Var.run();
                    break;
                }
                break;
            default:
                ((qj9) obj2).Q.S1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
