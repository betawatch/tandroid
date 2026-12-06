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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn7 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cn7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x03ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L175;
     */
    @Override // mkc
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
                in7 in7Var = (in7) obj2;
                in7Var.a2 = (String) obj;
                q97 q97Var = in7Var.k2;
                ul.r(q97Var);
                ul.f3(q97Var, 100L);
                break;
            case 1:
                fo7 fo7Var = (fo7) obj2;
                View view = (View) obj;
                ya yaVar = fo7Var.b;
                if (view instanceof eo7) {
                    yaVar.getClass();
                    int S = RecyclerView.S(view);
                    yfc G = yaVar.h3.G(S);
                    if (G != null) {
                        eo7 eo7Var = (eo7) view;
                        eo7Var.setPosition(fo7Var.c(S));
                        eo7Var.b(fo7Var.f == G.d, true);
                        boolean contains = fo7Var.e.contains(Integer.valueOf(G.d));
                        if (eo7Var.h != contains) {
                            eo7Var.h = contains;
                            eo7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                ya yaVar2 = (ya) obj2;
                View view2 = (View) obj;
                if (view2 instanceof eo7) {
                    gib gibVar = (gib) yaVar2.p3;
                    gibVar.b.getClass();
                    ((eo7) view2).setPosition(gibVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                kq7 kq7Var = (kq7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    kq7Var.y0();
                    break;
                }
                break;
            case 4:
                ((View) obj2).invalidate();
                break;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    jz7.s(2131749550, tL_starGiftUnique);
                    break;
                }
                break;
            case 6:
                ((g61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 7:
                oib oibVar = (oib) ((q38) obj2);
                kjb kjbVar = oibVar.e2;
                kjbVar.Y0.p((k97) obj);
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null && kjbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(ufbVar.y);
                    boolean z = !isEmpty;
                    ((gm8) kjbVar.k1.c).a(!kjbVar.Y0.j(), false);
                    kjbVar.k1.setVisibility(0);
                    kjbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new ga8((byte) 18, (Object) oibVar, z)).start();
                }
                if (kjbVar.B0.i()) {
                    ArrayList arrayList2 = kjbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            ufb ufbVar2 = ((en2) obj3).n;
                            if (ufbVar2 != null && ufbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                kjbVar.l0(i, true, true);
                break;
            case 8:
                v58 v58Var = (v58) obj2;
                Integer num = (Integer) obj;
                FrameLayout frameLayout = v58Var.h;
                if (v58Var.getContext() != null) {
                    r7 = v58Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num.intValue() - ul.n;
                    if (fma.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= ul.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((v58Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        n63 n63Var = n63.h;
                        duration.setInterpolator(n63Var).start();
                        v58Var.N.animate().alpha(intValue > ul.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(n63Var);
                        break;
                    }
                }
                break;
            case 9:
                pa8 pa8Var = (pa8) obj2;
                View view3 = (View) obj;
                wa8 wa8Var = pa8Var.q0;
                if (!(view3 instanceof sa8)) {
                    if (!(view3 instanceof ksb)) {
                        if (!(view3 instanceof oa8)) {
                            if (!(view3 instanceof vj5)) {
                                if (!(view3 instanceof ca8)) {
                                    if (!(view3 instanceof va8)) {
                                        if (view3 instanceof na8) {
                                            ((na8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        pa8Var.l((va8) view3);
                                        break;
                                    }
                                } else {
                                    ((ca8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(wa8Var.getThemedColor(svb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(wa8Var.getThemedColor(svb.d6));
                            ((oa8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(wa8Var.getThemedColor(svb.d6));
                        ((ksb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(wa8Var.getThemedColor(svb.d6));
                    ((sa8) view3).updateColors();
                    break;
                }
                break;
            case 10:
                ((ka8) obj2).b((Canvas) obj);
                break;
            case 11:
                ((na8) obj2).c.d();
                break;
            case 12:
                dkb dkbVar = (dkb) obj2;
                dkbVar.k1 = false;
                dkbVar.U();
                break;
            case 13:
                ge8 ge8Var = (ge8) obj2;
                ge8Var.A1.b(ge8Var.D1, true, 0, ((Long) obj).longValue());
                ge8Var.dismiss();
                break;
            case 14:
                rn8 rn8Var = (rn8) obj2;
                tn8 tn8Var = (tn8) obj;
                rn8Var.h = tn8Var;
                rn8Var.c.a(tn8Var, true);
                ul.f3(new dk8(rn8Var, (byte) 8), 200L);
                break;
            case 15:
                ((os1) obj2).E(((Integer) obj).intValue());
                break;
            case 16:
                eq8 eq8Var = (eq8) obj2;
                eq8Var.r = ((Integer) obj).intValue();
                View I1 = eq8Var.d.I1(4);
                if (I1 instanceof atb) {
                    atb atbVar = (atb) I1;
                    if (atbVar.getFixedSize() <= 0 && eq8Var.r > 0) {
                        atbVar.setText(eq8Var.a0());
                        eq8Var.Z(true);
                        break;
                    }
                }
                eq8Var.d.h3.O(true);
                eq8Var.Z(true);
                break;
            case 17:
                tfb tfbVar = (tfb) obj;
                hmc hmcVar = ((jt8) obj2).n;
                if (hmcVar != null) {
                    hmcVar.setHDRInfo(tfbVar);
                    break;
                }
                break;
            case 18:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.F0(true);
                break;
            case 19:
                db6[] db6VarArr = (db6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = db6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                n63 n63Var2 = n63.h;
                er8.t(scaleY, n63Var2, 600L);
                db6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(n63Var2).setDuration(600L).start();
                break;
            case 20:
                f69 f69Var = (f69) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (f69Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        f69Var.G = true;
                    } else {
                        f69Var.E = tL_messages_stickerSet;
                    }
                    f69Var.e();
                    break;
                }
                break;
            case 21:
                y69 y69Var = (y69) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                i79 i79Var = y69Var.b;
                if (!y69Var.F && tL_exportedContactToken != null) {
                    y69Var.r = tL_exportedContactToken;
                    y69Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = y69Var.c.b;
                    if (!TextUtils.equals(i79Var.f, str2) || i79Var.h) {
                        i79Var.f = str2;
                        i79Var.h = false;
                        i79Var.I5 = null;
                        i79Var.J5 = 0;
                    }
                    if (!TextUtils.equals(i79Var.d, str)) {
                        i79Var.d = str;
                        Utilities.e.b(new fp3(str, new a79(i79Var, str, (byte) 0)));
                    }
                    i79Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 22:
                i79 i79Var2 = (i79) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    i79Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                i79Var2.invalidate();
                break;
            case 23:
                z79 z79Var = (z79) obj2;
                z79Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", z79Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                gw1 gw1Var = new gw1(bundle);
                gw1Var.ba = true;
                z79Var.presentFragment(gw1Var);
                break;
            case 24:
                ul.v1((s52) obj2);
                ul.f3((Runnable) obj, 80L);
                break;
            case 25:
                k89 k89Var = (k89) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = k89Var.L;
                if (!k89Var.U) {
                    k89Var.J = bitmap;
                    Bitmap bitmap2 = k89Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    k89Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    k89Var.M = paint;
                    paint.setShader(k89Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    ul.i(colorMatrix, svb.I.o() ? 0.08f : 1.25f);
                    ul.h(colorMatrix, svb.I.o() ? 0.02f : -0.15f);
                    k89Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    k89Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    k89Var.J.recycle();
                    break;
                }
            case 26:
                jc9 jc9Var = (jc9) obj2;
                jc9Var.R1.setLoading(false);
                bo0.j(jc9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 27:
                ((Boolean) obj).getClass();
                lk9 lk9Var = ((nk9) obj2).d;
                if (lk9Var != null) {
                    lk9Var.run();
                    break;
                }
                break;
            case 28:
                ((yn9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
            default:
                op9 op9Var = (op9) obj2;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str3;
                    op9Var.U1(pageblockmath);
                    break;
                }
                break;
        }
    }
}
