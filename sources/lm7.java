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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm7 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lm7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d6, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // qic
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
                rm7 rm7Var = (rm7) obj2;
                rm7Var.a2 = (String) obj;
                a97 a97Var = rm7Var.k2;
                pl.r(a97Var);
                pl.f3(a97Var, 100L);
                break;
            case 1:
                on7 on7Var = (on7) obj2;
                View view = (View) obj;
                wa waVar = on7Var.b;
                if (view instanceof nn7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    cec G = waVar.g3.G(S);
                    if (G != null) {
                        nn7 nn7Var = (nn7) view;
                        nn7Var.setPosition(on7Var.c(S));
                        nn7Var.b(on7Var.f == G.d, true);
                        boolean contains = on7Var.e.contains(Integer.valueOf(G.d));
                        if (nn7Var.h != contains) {
                            nn7Var.h = contains;
                            nn7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                wa waVar2 = (wa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof nn7) {
                    kgb kgbVar = (kgb) waVar2.o3;
                    kgbVar.b.getClass();
                    ((nn7) view2).setPosition(kgbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                up7 up7Var = (up7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    up7Var.y0();
                    break;
                }
                break;
            case 4:
                xq7 xq7Var = (xq7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = xq7Var.d;
                if (!xq7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    xq7.r1(xq7Var.b[0]);
                    xq7Var.s1(true);
                    break;
                }
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    tx7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((b61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                sgb sgbVar = (sgb) ((c28) obj2);
                ohb ohbVar = sgbVar.y2;
                ohbVar.Y0.p((u87) obj);
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null && ohbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(wdbVar.y);
                    boolean z = !isEmpty;
                    ((sk8) ohbVar.k1.c).a(!ohbVar.Y0.j(), false);
                    ohbVar.k1.setVisibility(0);
                    ohbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new r88((byte) 18, (Object) sgbVar, z)).start();
                }
                if (ohbVar.B0.i()) {
                    ArrayList arrayList2 = ohbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            wdb wdbVar2 = ((bn2) obj3).n;
                            if (wdbVar2 != null && wdbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                ohbVar.l0(i, true, true);
                break;
            case 9:
                e48 e48Var = (e48) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = e48Var.h;
                if (e48Var.getContext() != null) {
                    r7 = e48Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - pl.n;
                    if (mka.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= pl.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((e48Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        k63 k63Var = k63.h;
                        duration.setInterpolator(k63Var).start();
                        e48Var.N.animate().alpha(intValue > pl.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(k63Var);
                        break;
                    }
                }
                break;
            case 10:
                a98 a98Var = (a98) obj2;
                View view3 = (View) obj;
                h98 h98Var = a98Var.q0;
                if (!(view3 instanceof d98)) {
                    if (!(view3 instanceof qqb)) {
                        if (!(view3 instanceof z88)) {
                            if (!(view3 instanceof hj5)) {
                                if (!(view3 instanceof n88)) {
                                    if (!(view3 instanceof g98)) {
                                        if (view3 instanceof y88) {
                                            ((y88) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        a98Var.l((g98) view3);
                                        break;
                                    }
                                } else {
                                    ((n88) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(h98Var.getThemedColor(wtb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(h98Var.getThemedColor(wtb.d6));
                            ((z88) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(h98Var.getThemedColor(wtb.d6));
                        ((qqb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(h98Var.getThemedColor(wtb.d6));
                    ((d98) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((v88) obj2).b((Canvas) obj);
                break;
            case 12:
                ((y88) obj2).c.d();
                break;
            case 13:
                hib hibVar = (hib) obj2;
                hibVar.k1 = false;
                hibVar.U();
                break;
            case 14:
                rc8 rc8Var = (rc8) obj2;
                rc8Var.A1.b(rc8Var.D1, true, 0, ((Long) obj).longValue());
                rc8Var.dismiss();
                break;
            case 15:
                dm8 dm8Var = (dm8) obj2;
                fm8 fm8Var = (fm8) obj;
                dm8Var.h = fm8Var;
                dm8Var.c.a(fm8Var, true);
                pl.f3(new rj8(dm8Var, (byte) 3), 200L);
                break;
            case 16:
                ((js1) obj2).D(((Integer) obj).intValue());
                break;
            case 17:
                oo8 oo8Var = (oo8) obj2;
                oo8Var.r = ((Integer) obj).intValue();
                View I1 = oo8Var.d.I1(4);
                if (I1 instanceof grb) {
                    grb grbVar = (grb) I1;
                    if (grbVar.getFixedSize() <= 0 && oo8Var.r > 0) {
                        grbVar.setText(oo8Var.a0());
                        oo8Var.Z(true);
                        break;
                    }
                }
                oo8Var.d.g3.O(true);
                oo8Var.Z(true);
                break;
            case 18:
                vdb vdbVar = (vdb) obj;
                lkc lkcVar = ((tr8) obj2).n;
                if (lkcVar != null) {
                    lkcVar.setHDRInfo(vdbVar);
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
                oa6[] oa6VarArr = (oa6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.a7;
                ViewPropertyAnimator scaleY = oa6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                k63 k63Var2 = k63.h;
                op8.t(scaleY, k63Var2, 600L);
                oa6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(k63Var2).setDuration(600L).start();
                break;
            case 21:
                m49 m49Var = (m49) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (m49Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        m49Var.G = true;
                    } else {
                        m49Var.E = tL_messages_stickerSet;
                    }
                    m49Var.e();
                    break;
                }
                break;
            case 22:
                g59 g59Var = (g59) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                q59 q59Var = g59Var.b;
                if (!g59Var.F && tL_exportedContactToken != null) {
                    g59Var.r = tL_exportedContactToken;
                    g59Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = g59Var.c.b;
                    if (!TextUtils.equals(q59Var.f, str2) || q59Var.h) {
                        q59Var.f = str2;
                        q59Var.h = false;
                        q59Var.I5 = null;
                        q59Var.J5 = 0;
                    }
                    if (!TextUtils.equals(q59Var.d, str)) {
                        q59Var.d = str;
                        Utilities.e.b(new zo3(str, new i59(q59Var, str, (byte) 0)));
                    }
                    q59Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                q59 q59Var2 = (q59) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    q59Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                q59Var2.invalidate();
                break;
            case 24:
                h69 h69Var = (h69) obj2;
                h69Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", h69Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                cw1 cw1Var = new cw1(bundle);
                cw1Var.ba = true;
                h69Var.presentFragment(cw1Var);
                break;
            case 25:
                pl.v1((o52) obj2);
                pl.f3((Runnable) obj, 80L);
                break;
            case 26:
                s69 s69Var = (s69) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = s69Var.L;
                if (!s69Var.U) {
                    s69Var.J = bitmap;
                    Bitmap bitmap2 = s69Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    s69Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    s69Var.M = paint;
                    paint.setShader(s69Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    pl.i(colorMatrix, wtb.I.o() ? 0.08f : 1.25f);
                    pl.h(colorMatrix, wtb.I.o() ? 0.02f : -0.15f);
                    s69Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    s69Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    s69Var.J.recycle();
                    break;
                }
            case 27:
                ta9 ta9Var = (ta9) obj2;
                ta9Var.R1.setLoading(false);
                wn0.j(ta9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                ui9 ui9Var = ((wi9) obj2).d;
                if (ui9Var != null) {
                    ui9Var.run();
                    break;
                }
                break;
            default:
                ((hm9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
